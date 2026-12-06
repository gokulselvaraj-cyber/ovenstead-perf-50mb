export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Premium {
  id: string;
  branchCode: string;
  status: string;
  effectiveDate?: string;
  currency: string;
  externalId: string;
  dueDate?: string;
  channel: string;
  reference: string;
  feeAmount?: number;
  customerId: string;
  limitAmount: number;
  note?: string;
  priority: number;
  score: number;
  ratePercent?: number;
  createdAt: string;
  active: boolean;
  amount?: number;
  region: string;
  accountId: string;
  approvedBy?: string;
  expiryDate: string;
  productCode: string;
  reasonCode?: string;
  attempts: number;
  term: number;
  riskBand?: string;
  updatedAt: string;
}
