export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Premium {
  id: string;
  customerId: string;
  riskBand: string;
  branchCode?: string;
  amount: number;
  productCode: string;
  active?: boolean;
  externalId: string;
  createdAt: string;
  dueDate?: string;
  expiryDate: string;
  note: string;
  effectiveDate?: string;
  reference: string;
  accountId: string;
  channel?: string;
  reasonCode: string;
  region: string;
  score?: number;
  priority: number;
  attempts: number;
  approvedBy?: string;
  currency: string;
  updatedAt: string;
  status?: string;
  feeAmount: number;
  term: number;
  ratePercent?: number;
  limitAmount: number;
}
