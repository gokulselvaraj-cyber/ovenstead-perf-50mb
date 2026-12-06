export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface ReconBreak {
  id: string;
  riskBand: string;
  effectiveDate: string;
  note?: string;
  customerId: string;
  attempts: number;
  productCode?: string;
  dueDate: string;
  externalId: string;
  accountId?: string;
  expiryDate: string;
  score: number;
  createdAt?: string;
  updatedAt: string;
  reasonCode: string;
  feeAmount?: number;
  ratePercent: number;
  channel: string;
  amount?: number;
  term: number;
  region: string;
  status?: string;
  active: boolean;
  limitAmount: number;
  branchCode?: string;
  approvedBy: string;
  priority: number;
  reference?: string;
  currency: string;
}
