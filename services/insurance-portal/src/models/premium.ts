export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Premium {
  id: string;
  active: boolean;
  riskBand: string;
  productCode?: string;
  amount: number;
  createdAt: string;
  status?: string;
  ratePercent: number;
  externalId: string;
  reference?: string;
  priority: number;
  attempts: number;
  updatedAt?: string;
  feeAmount: number;
  currency: string;
  accountId?: string;
  reasonCode: string;
  approvedBy: string;
  term?: number;
  region: string;
  score: number;
  note?: string;
  customerId: string;
  dueDate: string;
  channel?: string;
  branchCode: string;
  limitAmount: number;
  expiryDate?: string;
  effectiveDate: string;
}
