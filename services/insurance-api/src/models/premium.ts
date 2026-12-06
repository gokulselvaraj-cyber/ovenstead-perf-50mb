export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Premium {
  id: string;
  currency: string;
  accountId: string;
  effectiveDate?: string;
  region: string;
  branchCode: string;
  note?: string;
  attempts: number;
  term: number;
  expiryDate?: string;
  priority: number;
  externalId: string;
  ratePercent?: number;
  amount: number;
  customerId: string;
  feeAmount?: number;
  riskBand: string;
  limitAmount: number;
  dueDate?: string;
  createdAt: string;
  reasonCode: string;
  reference?: string;
  channel: string;
  updatedAt: string;
  approvedBy?: string;
  productCode: string;
  status: string;
  score?: number;
  active: boolean;
}
