export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface ReconBreak {
  id: string;
  currency: string;
  branchCode: string;
  approvedBy?: string;
  feeAmount: number;
  region: string;
  reference?: string;
  priority: number;
  effectiveDate: string;
  amount?: number;
  riskBand: string;
  updatedAt: string;
  channel?: string;
  reasonCode: string;
  note: string;
  active?: boolean;
  ratePercent: number;
  createdAt: string;
  term?: number;
  score: number;
  limitAmount: number;
  attempts?: number;
  status: string;
  externalId: string;
  expiryDate?: string;
  customerId: string;
  accountId: string;
  productCode?: string;
  dueDate: string;
}
