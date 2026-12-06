export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Premium {
  id: string;
  updatedAt: string;
  externalId: string;
  priority?: number;
  dueDate: string;
  currency: string;
  customerId?: string;
  active: boolean;
  effectiveDate: string;
  status?: string;
  score: number;
  riskBand: string;
  reference?: string;
  region: string;
  approvedBy: string;
  branchCode?: string;
  createdAt: string;
  accountId: string;
  note?: string;
  attempts: number;
  amount: number;
  term?: number;
  feeAmount: number;
  ratePercent: number;
  expiryDate?: string;
  productCode: string;
  channel: string;
  reasonCode?: string;
  limitAmount: number;
}
